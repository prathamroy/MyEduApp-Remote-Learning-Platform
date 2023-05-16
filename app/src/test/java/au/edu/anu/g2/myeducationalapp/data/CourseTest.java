package au.edu.anu.g2.myeducationalapp.data;

import static org.junit.Assert.assertEquals;

import static au.edu.anu.g2.myeducationalapp.data.Course.Discipline.COMP;

import org.junit.Before;
import org.junit.Test;

public class CourseTest {
    private static final String name = "Software Design Methodologies";
    private static final String code = "2100";
    private static final String discipline = "COMP";
    private static final int creditPoints = 6;
    private static final String college = "School of Computing";
    private static final String term = "Semester 1 2023";
    private static final String courseConvener = "Dr Bernardo Pereira Nunes";
    private static final String url = "cecc.anu.edu.au/comp2100";
    private static Course course;

    @Before
    public void setup() {
        course = new Course(name, discipline, code, college, creditPoints, term, url, courseConvener);
    }

    @Test
    public void testGetName() {
        assertEquals(name, course.getName());
    }

    @Test
    public void testGetDiscipline() {
        assertEquals(COMP, course.getDiscipline());
    }

    @Test
    public void testGetFullCode() {
        assertEquals("COMP2100", course.getFullCode());
    }

    @Test
    public void testGetCode() {
        assertEquals(code, course.getCode());
    }

    @Test
    public void testGetCreditPoints() {
        assertEquals(creditPoints, course.getCreditPoints());
    }

    @Test
    public void testCollege() {
        assertEquals(college, course.getCollege());
    }

    @Test
    public void testTerm() {
        assertEquals(term, course.getTerm());
    }

    @Test
    public void testURL() {
        assertEquals(url, course.getUrl());
    }

    @Test
    public void testCourseConvener() {
        assertEquals(courseConvener, course.getCourseConvener());
    }
}
