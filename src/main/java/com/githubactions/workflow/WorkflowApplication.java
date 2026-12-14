package com.githubactions.workflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@SpringBootApplication
@RestController

public class WorkflowApplication {


	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome to GitHub Actions Workflow";
	}

	public static void main(String[] args) {
		SpringApplication.run(WorkflowApplication.class, args);
	}


	// echo "# Gitthub-Actions-Workflow" >> README.md
	// git init
	// git add README.md
	// git commit -m "first commit"
	// git branch -M main
	// git remote add origin https://github.com/ajinkyapatil008/Gitthub-Actions-Workflow.git
	// git push -u origin main

}
