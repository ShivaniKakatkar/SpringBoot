package com.selectquery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("libraryDao")
public class LibraryDaoImpl implements LibraryDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    //select Single record
    @Override
    public Library getBookDetails(int bookId) {
        String query = "select * from library where bookId=?";
        RowMapper<Library> rowMapper = new RowMapperImpl();

        Library result = this.jdbcTemplate.queryForObject(query, rowMapper, bookId);
        return result;
    }
//  Select Multiple records
    @Override
    public List<Library> getAllBooks() {
        String query = "select * from library";
        List<Library> bookDetails = this.jdbcTemplate.query(query, new RowMapperImpl());
        return bookDetails;
    }

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}
