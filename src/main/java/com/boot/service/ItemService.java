package com.boot.service;

import java.util.HashMap;
import java.util.List;

import com.boot.dto.ItemDTO;

public interface ItemService {
	public int write(HashMap<String, String> param);
	public List<ItemDTO> list();
}
