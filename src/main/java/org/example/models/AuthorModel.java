package org.example.models;

import org.example.common.ConnectionString;
import org.example.common.constants.DateFormatConstant;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AuthorModel {
    private Integer id;
    private String name;
    private String dob;
    private String title;

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDob() {
        return dob;
    }

    public String getTitle() {
        return title;
    }

    public AuthorModel(Integer id, String name, String dob, String title) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.title = title;
    }

    public AuthorModel(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public AuthorModel() {
    }

    public static AuthorModel parseAuthor(ResultSet rs) {
        int id = ConnectionString.parseIntMySQL(rs, "id_author");
        String name = ConnectionString.parseStringMySQL(rs, "name");
        Date rawDate = ConnectionString.parseDateDB(rs, "date");
        String dob = "";
        if (rawDate != null) {
            SimpleDateFormat dateFormat = new SimpleDateFormat(DateFormatConstant.dateVi);
            dob = dateFormat.format(rawDate);
        }
        String title = ConnectionString.parseStringMySQL(rs, "title");
        return new AuthorModel(id, name, dob, title == null ? "" : title);
    }

    @Override
    public String toString() {
        return name == null ? "" : name;
    }
}
