package com.example.tayatu;

import com.example.tayatu.model.JobPost;
import com.example.tayatu.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class JobController {

    @Autowired
   private JobService jobService;

    @RequestMapping({"/" , "/home"})
    public  String Home (){
        System.out.println("home called");
        return "home";
    }

    @RequestMapping("/addjob")
    public  String addJob(){
        System.out.println("addjob called");

        return "addjob";
    }

    @PostMapping("/handleForm")
    public String handleForm(@ModelAttribute JobPost job, Model model) {
        jobService.addJob(job);
        model.addAttribute("jobPost", job);
        return "success"; // success.jsp
    }

    @GetMapping("viewalljobs")
    public  String viewallJobs(Model m){
        List<JobPost> jobs = jobService.getAllJobs();
        m.addAttribute("jobPosts", jobs);
        return "viewalljobs";
    }

    @GetMapping("success")
    public  String success(){
        System.out.println("succes callded");
        return "success";
    }
}
