package com.library.management.web;

import com.library.management.model.Member;
import com.library.management.service.LibraryService;
import com.library.management.validator.MemberValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * CRUD + search + validation for {@link Member} (Member module).
 */
@Controller
@RequestMapping("/members")
public class MemberController {

    private final LibraryService libraryService;
    private final MemberValidator memberValidator;

    @Autowired
    public MemberController(LibraryService libraryService, MemberValidator memberValidator) {
        this.libraryService = libraryService;
        this.memberValidator = memberValidator;
    }

    @InitBinder("member")
    public void initBinder(WebDataBinder binder) {
        binder.addValidators(memberValidator);
        binder.setDisallowedFields("id");
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword,
                        @RequestParam(value = "page", defaultValue = "0") int page,
                        @RequestParam(value = "size", defaultValue = "10") int size,
                        @RequestParam(value = "sortBy", defaultValue = "lastName") String sortBy,
                        @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir,
                        Model model) {
        Sort sort = Sort.by(sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Member> members = libraryService.searchMembers(keyword, pageable);

        model.addAttribute("members", members);
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        return "members/memberList";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("member", new Member());
        return "members/memberForm";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return libraryService.findMemberById(id).map(member -> {
            model.addAttribute("member", member);
            return "members/memberForm";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("errorMessage", "Member not found");
            return "redirect:/members";
        });
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return libraryService.findMemberById(id).map(member -> {
            model.addAttribute("member", member);
            model.addAttribute("issueHistory", libraryService.findIssueHistoryForMember(id));
            return "members/memberDetails";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("errorMessage", "Member not found");
            return "redirect:/members";
        });
    }

    @PostMapping({"/new", "/{id}/edit"})
    public String save(@PathVariable(required = false) Integer id,
                        @org.springframework.validation.annotation.Validated @ModelAttribute("member") Member member,
                        BindingResult result,
                        RedirectAttributes redirectAttributes) {
        if (id != null) {
            member.setId(id);
        }
        if (result.hasErrors()) {
            return "members/memberForm";
        }
        libraryService.saveMember(member);
        redirectAttributes.addFlashAttribute("successMessage", "Member \"" + member.getFullName() + "\" saved successfully");
        return "redirect:/members";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        libraryService.deleteMember(id);
        redirectAttributes.addFlashAttribute("successMessage", "Member deleted successfully");
        return "redirect:/members";
    }
}
