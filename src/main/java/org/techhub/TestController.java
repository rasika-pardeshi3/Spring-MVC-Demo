package org.techhub;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class TestController {
	@RequestMapping("/welcome")
	public String home() {
		return "welcome"; // index.jsp
	}

	@RequestMapping("/welcome")
	public String welcome() {
		return "welcome"; // welcome.jsp
	}
}
