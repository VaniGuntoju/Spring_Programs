package com.cbit.springmvc_miniproject.dao;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.cbit.springmvc_miniproject.model.CricketPlayer;
import com.cbit.springmvc_miniproject.query_constants.PlayerQueries;
import com.cbit.springmvc_miniproject.rowmapper.PlayerRowMapper;

public class IPlayerDaoImpl implements IPlayerDao {
     private JdbcTemplate jdbcTemplate;
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	@Override
	public int addPlayer(CricketPlayer cp) {
		return jdbcTemplate.update(PlayerQueries.SAVE_PLAYER,cp.getName(),cp.getAge(),cp.getRole(),cp.getMatches(),cp.getScore(),cp.getAddress());
	}
	@Override
	public List<CricketPlayer> getAllPlayers() {
		
		return  jdbcTemplate.query(PlayerQueries.ALL_PLAYERS, new PlayerRowMapper());
	}
	@Override
	public int deletePlayerById(int id) {	
		return jdbcTemplate.update(PlayerQueries.DELETE_PLAYER,id);
	}

}
