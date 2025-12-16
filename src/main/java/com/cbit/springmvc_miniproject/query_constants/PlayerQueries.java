package com.cbit.springmvc_miniproject.query_constants;

public interface PlayerQueries {
	
	 String SAVE_PLAYER="insert into players(name,age,role,matches,score,address) values(?,?,?,?,?,?)";
      String ALL_PLAYERS="select * from players";
      
	  String DELETE_PLAYER = "delete from players where id=?";

}
