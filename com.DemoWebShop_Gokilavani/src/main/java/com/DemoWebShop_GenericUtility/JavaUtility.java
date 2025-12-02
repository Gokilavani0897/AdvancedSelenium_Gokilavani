package com.DemoWebShop_GenericUtility;

import java.time.LocalDateTime;

public class JavaUtility {
	
	public String localdataandtime()
	{
		String time = LocalDateTime.now().toString().replace(".", "").replace(":", "").replace("-", "");
		return time;
	}
}
