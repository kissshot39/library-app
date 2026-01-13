package com.group.libraryapp.service.user.loanhistory;

import com.group.libraryapp.domain.book.Book;
import com.group.libraryapp.domain.user.User;
import com.group.libraryapp.domain.user.loanhistory.UserLoanHistory;
import com.group.libraryapp.domain.user.loanhistory.UserLoanHistoryRepository;
import com.group.libraryapp.dto.user.loanhistory.UserLoanHistoryRequest;
import com.group.libraryapp.dto.user.loanhistory.UserReturnRequest;
import com.group.libraryapp.service.book.BookService;
import com.group.libraryapp.service.user.UserServiceV2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class UserLoanHistoryService {

    private UserServiceV2 userServiceV2;
    private BookService bookService;
    private UserLoanHistoryRepository userLoanHistoryRepository;

    public UserLoanHistoryService(
            UserServiceV2 userServiceV2,
            BookService bookService,
            UserLoanHistoryRepository userLoanHistoryRepository) {

        this.userServiceV2 = userServiceV2;
        this.bookService = bookService;
        this.userLoanHistoryRepository = userLoanHistoryRepository;
    }

    @Transactional
    public void loanBook(UserLoanHistoryRequest request) {
        String bookName = request.getBookName();
        Book book = bookService.findByBookName(bookName);

        boolean isReturn = userLoanHistoryRepository.existsByBookNameAndIsReturn(book.getName(), false);
        if (isReturn) {
            throw new IllegalArgumentException("이미 대여되었습니다.");
        }

        User user = userServiceV2.findByUserName(request.getUserName());
        UserLoanHistory userLoanHistory = new UserLoanHistory(user, book);
        userLoanHistoryRepository.save(userLoanHistory);

    }

    @Transactional
    public void returnBook(UserReturnRequest request) {

        User user = userServiceV2.findByUserName(request.getUserName());
        Book book = bookService.findByBookName(request.getBookName());

        UserLoanHistory userLoanHistory = userLoanHistoryRepository.findByUserAndBook(
                user,
                book).orElseThrow(IllegalArgumentException::new);
        if (userLoanHistory.isReturn()) {
            throw new IllegalArgumentException("이미 반납되어있습니다.");
        }
        userLoanHistory.returnBook();
    }







//    @Transactional
//    public void loanBook(UserLoanHistoryRequest request) {
//        String bookName = request.getBookName();
//        Book book = bookService.findByBookName(bookName);
//
//        boolean isReturn = userLoanHistoryRepository.existsByBookNameAndIsReturn(bookName, false);
//        if (isReturn) {
//            throw new IllegalArgumentException("이미 대여되었습니다.");
//        }
//
//        Long userId = userServiceV2.getUserIdByUserName(request.getUserName());
//        UserLoanHistory userLoanHistory = new UserLoanHistory(userId, bookName);
//        userLoanHistoryRepository.save(userLoanHistory);
//
//    }



//    @Transactional
//    public void returnBook(UserReturnRequest request) {
//        Long userId = userServiceV2.getUserIdByUserName(request.getUserName());
//        String bookName = request.getBookName();
////        boolean isReturn = userLoanHistoryRepository.existsByUserIdAndBookNameAndIsReturn(
////                userId,
////                request.getBookName(),
////                true);
////        if (isReturn) {
////            throw new IllegalArgumentException("이미 반납되어있습니다.");
////        }
//        UserLoanHistory userLoanHistory = userLoanHistoryRepository.findByUserIdAndBookName(
//                userId,
//                bookName).orElseThrow(IllegalArgumentException::new);
//        if (userLoanHistory.isReturn()) {
//            throw new IllegalArgumentException("이미 반납되어있습니다.");
//        }
//        userLoanHistory.returnBook();
//    }


}
