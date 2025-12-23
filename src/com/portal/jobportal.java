package com.portal;

public class jobportal {

    public void assignJob(job job, freelacer freelancer) {
        System.out.println("Assigning job '" + job.getTitle() +
                "' to freelancer " + freelancer.getName());
    }

    public freelacer compareFreelancers(freelacer f1, freelacer f2) {
        if (f1.getRating() > f2.getRating()) {
            return f1;
        } else {
            return f2;
        }
    }
}
