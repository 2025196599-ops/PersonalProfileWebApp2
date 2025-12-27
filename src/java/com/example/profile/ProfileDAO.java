/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.example.profile;

import java.sql.*;
import java.util.*;

public class ProfileDAO {

    public boolean insert(ProfileBean p) throws SQLException, Exception {
        String sql = "INSERT INTO APP.PROFILE (STUDENT_ID, NAME, PROGRAM, EMAIL, HOBBIES, INTRO) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, p.getStudentId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgram());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntro());
            
            int rows = ps.executeUpdate();
            return rows > 0; // Return true if insert was successful
            
        } catch (SQLException e) {
            // Re-throw so servlet can handle it
            throw e;
        }
    }
    
    public boolean studentIdExists(String studentId) throws SQLException, Exception {
        String sql = "SELECT COUNT(*) FROM APP.PROFILE WHERE STUDENT_ID = ?";
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, studentId);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0; // Returns true if count > 0
            }
            return false;
        }
    }

    public List<ProfileBean> findAll() throws SQLException, Exception {
        String sql = "SELECT * FROM APP.PROFILE ORDER BY NAME";
        List<ProfileBean> list = new ArrayList<>();
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public List<ProfileBean> search(String q) throws SQLException, Exception {
        String sql = "SELECT * FROM APP.PROFILE WHERE STUDENT_ID LIKE ? OR LOWER(NAME) LIKE ?";
        List<ProfileBean> list = new ArrayList<>();
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, "%" + q + "%");
            ps.setString(2, "%" + q.toLowerCase() + "%");
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }
    
    public List<String> getAllPrograms() throws SQLException, Exception {
        String sql = "SELECT DISTINCT PROGRAM FROM APP.PROFILE ORDER BY PROGRAM";
        List<String> programs = new ArrayList<>();
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                programs.add(rs.getString("PROGRAM"));
            }
        }
        return programs;
    }
    
    public List<ProfileBean> filterByProgram(String program) throws SQLException, Exception {
        String sql = "SELECT * FROM APP.PROFILE WHERE PROGRAM = ? ORDER BY NAME";
        List<ProfileBean> list = new ArrayList<>();
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, program);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }
    
    public List<ProfileBean> filterByHobby(String hobby) throws SQLException, Exception {
        String sql = "SELECT * FROM APP.PROFILE WHERE LOWER(HOBBIES) LIKE ? ORDER BY NAME";
        List<ProfileBean> list = new ArrayList<>();
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, "%" + hobby.toLowerCase() + "%");
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }

    public ProfileBean findById(int id) throws Exception {
        String sql = "SELECT * FROM APP.PROFILE WHERE ID = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return map(rs);
            }
            return null;
        }
    }

    public void update(ProfileBean p) throws Exception {
        String sql = "UPDATE APP.PROFILE SET STUDENT_ID=?, NAME=?, PROGRAM=?, EMAIL=?, HOBBIES=?, INTRO=? WHERE ID=?";
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, p.getStudentId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgram());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntro());
            ps.setInt(7, p.getId());
            
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM APP.PROFILE WHERE ID = ?";
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
    public void deleteAll() throws Exception {
        String sql = "DELETE FROM APP.PROFILE";
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.executeUpdate();
        }
    }

    private ProfileBean map(ResultSet rs) throws SQLException {
        ProfileBean p = new ProfileBean();
        // Use UPPERCASE column names for Derby
        p.setId(rs.getInt("ID"));
        p.setStudentId(rs.getString("STUDENT_ID"));
        p.setName(rs.getString("NAME"));
        p.setProgram(rs.getString("PROGRAM"));
        p.setEmail(rs.getString("EMAIL"));
        p.setHobbies(rs.getString("HOBBIES"));
        p.setIntro(rs.getString("INTRO"));
        return p;
    }
}