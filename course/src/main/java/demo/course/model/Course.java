package demo.course.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	      private int id;

	    private String coursename;

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getCoursename() {
			return coursename;
		}

		public void setCoursename(String coursename) {
			this.coursename = coursename;
		}

		@Override
		public String toString() {
			return "Course [id=" + id + ", coursename=" + coursename + "]";
		}

		public Course(int id, String coursename) {
			super();
			this.id = id;
			this.coursename = coursename;
		}

		public Course() {
			super();
			// TODO Auto-generated constructor stub
		}
	

}
