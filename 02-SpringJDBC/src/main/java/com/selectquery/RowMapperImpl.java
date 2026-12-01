package com.selectquery;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RowMapperImpl implements RowMapper<Library> {

    @Override
    public Library mapRow(ResultSet rs, int rowNum) throws SQLException {
        Library library = new Library();
        library.setBookId(rs.getInt(1));
        library.setName(rs.getString(2));
        library.setPrice(rs.getDouble(3));
        return library;
    }
}
