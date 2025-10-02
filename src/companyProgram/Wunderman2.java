//////////Second highest salary

package companyProgram;
public class Wunderman2 {

	Emp                Sal 

	 id  name          empid  sal
	 
	 
	 select e.name, s.sal from emp e, Sal s where e.id=s.empid  where sal= (select max(sal) from Sal);
}
