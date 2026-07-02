package com.rudra;

public class Course{
    private int CourseId;
    private String CourseName;
    private String Duration;
    private String trainer;

    public Course(){
        System.out.println("Course()constr in course");
    }

    public Course(int CourseId, String CourseName, String Duration, String trainer){

        this.CourseId=CourseId;
        this.CourseName=CourseName;
        this.Duration=Duration;
        this.trainer=trainer;

    }

    public int getCourseId(){
        return CourseId;
    }
    public void setCourseId(int CourseId){
        this.CourseId=CourseId;
        
    }
    public String getCourseName(){
        return CourseName;
    }
    public void setCourseName(String CourseName){
        this.CourseName=CourseName;

    }
    public String getDuration(){
        return Duration;
    }
    public void setDuration(String Duration){
        this.Duration=Duration;

    }
    public String gettrainer(){
        return trainer;
    }
    public void settrainer(String trainer){
        this.trainer=trainer;

    }

    public String toString(){
        return "Course[CourseId = " +CourseId + ", Course Name = "+ CourseName +", Duration = "+Duration +", Trainer = "+ trainer+"]";

    }
 
}
