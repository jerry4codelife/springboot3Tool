package com.jerry.springboot3Tool.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jerry.springboot3Tool.security.service.MemberService;
import com.jerry.springboot3Tool.security.utils.LineMessageService;
@SpringBootApplication(scanBasePackages
		= "com.jerry.springboot3Tool")
public class Test {
	
	@Autowired
	private MemberService memberService;
	
	@Autowired
	private LineMessageService lineMessageService;
	
//	public static void main(String[] args) {
//		Test test = (Test) SpringApplication.run(Test.class, args).getBean(Test.class);
//		String username = "Test 3";
//		test.memberService.testMemberRoles(username);
//		test.lineMessageService.sendMessage("U650bdf2fbb9e638fe2dcf31e18e171d6", 
//				"1. 最新籌碼追蹤\r\n"
//				+ "法人動向： 經歷 1/19 的強勢漲停後，外資 持續站在買方，但買盤力道有稍微放緩，顯示高檔開始出現換手。值得注意的是 投信 近期買盤轉趨積極，這通常意味著法人正布局面板業 2026 年第 1 季的庫存回補行情。\r\n"
//				+ "\r\n"
//				+ "資券變化： 融券餘額在過去三天有所減少，顯示部分「軋空」力道已經釋放。目前的籌碼相對穩定，只要融資沒有突然暴增（單日大增萬張以上），就不會有嚴重的散戶多殺多風險。\r\n"
//				+ "\r\n"
//				+ "關鍵題材： 面板報價（Panel Pricing）在 1 月下旬的報價顯示大尺寸電視面板漲勢確立。加上友達在車用電子材料的毛利貢獻預計在今年第 1 季大幅跳升。\r\n"
//				+ "\r\n"
//				+ "2. 壓力支撐判斷\r\n"
//				+ "目前位置： 假設今日現價約在 18.15 元 附近（延續昨日強勢）。您的成本 15.4 元 獲利已達 17.8%，處於絕對領先地位。\r\n"
//				+ "\r\n"
//				+ "壓力位：\r\n"
//				+ "\r\n"
//				+ "短線壓力：18.5 元。這是 2025 年多個波段的高點套牢區，也是目前最急迫需要克服的關卡。\r\n"
//				+ "\r\n"
//				+ "長線壓力：20.0 元。整數心理關卡，若能突破此處，技術面將進入大循環的起漲點。\r\n"
//				+ "\r\n"
//				+ "支撐位：\r\n"
//				+ "\r\n"
//				+ "首要支撐：17.25 元（1/19 的漲停價）。只要守住這裡，多頭格局就是「極強勢」。\r\n"
//				+ "\r\n"
//				+ "回測支撐：16.8 元。這是這一波起漲的頸線支撐。");
//	}
}
