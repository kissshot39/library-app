package com.group.libraryapp.domain.user.loanhistory;

import com.group.libraryapp.domain.book.Book;
import com.group.libraryapp.domain.user.User;

import javax.persistence.*;

@Entity
public class UserLoanHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    private Long userId;
    @ManyToOne
    private User user;


//    private String bookName;
    @ManyToOne
    private Book book;

    private boolean isReturn;

    protected UserLoanHistory() {}

    public UserLoanHistory(User user, Book book) {
        this.user = user;
        this.book = book;
        this.isReturn = false;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public void returnBook() {
        isReturn = true;
    }

    public boolean isReturn() {
        return isReturn;
    }
}
