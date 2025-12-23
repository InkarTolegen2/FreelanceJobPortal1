package com.portal;

public class Main {
    public static void main(String[] args) {

        job job1 = new job(1, "Website Development", 1000);
        job job2 = new job(2, "Mobile App Design", 1500);

        freelacer freelancer1 = new freelacer("Alice", "Web Developer", 4.8);
        freelacer freelancer2 = new freelacer("Bob", "UI Designer", 4.5);

        jobportal portal = new jobportal();

        System.out.println(job1);
        System.out.println(job2);
        System.out.println(freelancer1);
        System.out.println(freelancer2);

        portal.assignJob(job1, freelancer1);

        freelacer best = portal.compareFreelancers(freelancer1, freelancer2);
        System.out.println("Best freelancer: " + best.getName());
    }
}
