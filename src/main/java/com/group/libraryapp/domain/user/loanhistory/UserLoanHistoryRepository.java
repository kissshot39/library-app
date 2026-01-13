package com.group.libraryapp.domain.user.loanhistory;

import com.group.libraryapp.domain.book.Book;
import com.group.libraryapp.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserLoanHistoryRepository extends JpaRepository<UserLoanHistory, Long> {
    boolean existsByBookNameAndIsReturn(String bookName, boolean isReturn);

    boolean existsByUserIdAndBookNameAndIsReturn(Long userId, String bookName, boolean isReturn);

    Optional<UserLoanHistory> findByUserAndBook(User user, Book book);
}
