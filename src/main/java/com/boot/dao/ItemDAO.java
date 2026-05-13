package com.boot.dao;

import java.util.HashMap;
import java.util.List;

import com.boot.dto.ItemDTO;

public interface ItemDAO {
	public void write(HashMap<String, String> param);
	public List<ItemDTO> list();
}