package com.boot.service;

import java.util.HashMap;
import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boot.dao.ItemDAO;
import com.boot.dto.ItemDTO;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ItemServiceImpl implements ItemService{
	@Autowired
    private SqlSession sqlSession;
	
	@Override
	public int write(HashMap<String, String> param) {
		ItemDAO dao = sqlSession.getMapper(ItemDAO.class);
		dao.write(param);
		
		return 0;
	}

	@Override
	public List<ItemDTO> list() {
		ItemDAO dao = sqlSession.getMapper(ItemDAO.class);
		List<ItemDTO> list = dao.list();
		
		return list;
	}

}
