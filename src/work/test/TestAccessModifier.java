package work.test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InaccessibleObjectException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Predicate;

import work.A;
import work.NayanTest;

class myClass1 extends Error{
	
}
 
public class TestAccessModifier extends A{
	
	public static void main(String[] args) {
		String s="java".replace('a', 'Z');
		System.out.println(s);
		TestAccessModifier obj=new TestAccessModifier();
		System.out.println(obj.b);
		A a=new A();
		
		System.out.println(a.d);
		System.out.println(obj.b);
	}
}
