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
public class ItemWriteService implements ItemService {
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
		throw new UnsupportedOperationException("ItemWriteService에서는 list 기능을 지원하지 않습니다.");
	}
}