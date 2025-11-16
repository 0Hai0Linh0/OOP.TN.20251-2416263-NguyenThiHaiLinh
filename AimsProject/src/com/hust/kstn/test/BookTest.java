package com.hust.kstn.test;
import java.util.ArrayList;
import java.util.List;

import com.hust.kstn.models.Book;
import com.hust.kstn.models.BookAuthor;
public class BookTest {
    public static void main (String[]arg){
        List<BookAuthor> authors = new ArrayList<>();
        BookAuthor author1 = new BookAuthor("James Clear",1986,"Writer specializing in habits, decision-making, and continuous improvement.");
        BookAuthor author2 = new BookAuthor("John Doe",1975,"Researcher in behavioral psychology with multiple publications.");
        BookAuthor author3 = new BookAuthor("Anna Smith",1982,"Editor and contributor to various self-help and productivity books.");
        authors.add(author1);
        authors.add(author2);
        authors.add(author3);
        Book book = new Book("Atomic Habits - Extended Edition",25.50,"Self-help",420,authors);
        book.showBook();
    }
}
/* cd "/Users/linhnguyen/Documents/GitHub/OOP.TN.20251-202416263_NguyenThiHaiLinh/AimsProject"
linhnguyen@192 AimsProject % javac com/hust/kstn/models/*.java com/hust/kstn/test/StoreTest.java

zsh: no matches found: com/hust/kstn/models/*.java
linhnguyen@192 AimsProject % javac -cp src src/com/hust/kstn/models/*.java src/com/hust/kstn/test/StoreTest.java

linhnguyen@192 AimsProject % java -cp src com.hust.kstn.test.StoreTest */
