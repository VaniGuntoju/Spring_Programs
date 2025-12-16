package com.cbit.springmvc_miniproject.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.cbit.springmvc_miniproject.model.CricketPlayer;

public class PlayerRowMapper implements RowMapper {

	@Override
	public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
		CricketPlayer cp=new CricketPlayer();
		cp.setId(rs.getInt("id"));
		cp.setName(rs.getString("name"));
		cp.setAge(rs.getInt("age"));
		cp.setRole(rs.getString("role"));
		cp.setMatches(rs.getInt("matches"));
		cp.setScore(rs.getInt("score"));
		cp.setAddress(rs.getString("address"));
		return cp;
	}

}
