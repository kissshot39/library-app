package com.group.libraryapp.controller.user.UserLoanHistory;

import com.group.libraryapp.dto.user.loanhistory.UserLoanHistoryRequest;
import com.group.libraryapp.dto.user.loanhistory.UserReturnRequest;
import com.group.libraryapp.service.user.loanhistory.UserLoanHistoryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserLoanHistoryController {
    private final UserLoanHistoryService userLoanHistoryService;

    public UserLoanHistoryController(UserLoanHistoryService userLoanHistoryService) {
        this.userLoanHistoryService = userLoanHistoryService;
    }

    @PostMapping("/book/loan")
    public void bookLoan(@RequestBody UserLoanHistoryRequest request) {
        userLoanHistoryService.loanBook(request);
    }

    @PutMapping("/book/return")
    public void bookReturn(@RequestBody UserReturnRequest request) {
        userLoanHistoryService.returnBook(request);
    }
}
