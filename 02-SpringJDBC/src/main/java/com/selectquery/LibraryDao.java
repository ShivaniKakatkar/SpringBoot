package com.selectquery;

import java.util.List;

public interface LibraryDao {
    Library getBookDetails(int bookId);
    List<Library> getAllBooks();
}
