package com.boot.controller;

import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.boot.dto.ItemDTO;
import com.boot.service.ItemService;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class ItemController {
	
	@Autowired
	private ItemService itemWriteService;
	
	@Autowired
	private ItemService itemContentService;
	
	@RequestMapping("/item_write")
	public void item_write() {
		log.info("@#item_write");
	}
	
	@RequestMapping("/write_result")
	public String write(@RequestParam HashMap<String, String> param, Model model) {
		log.info("@# write_result()");
		
		itemWriteService.write(param);
		
		return "write_result";
	}
	
	@RequestMapping("/content_view")
	public String content_view(HttpServletRequest request, Model model) {
		log.info("@# content_view()");
		
		List<ItemDTO> content_view = itemContentService.list();
		model.addAttribute("list", content_view);
		
		return "content_view"; 
	}
}