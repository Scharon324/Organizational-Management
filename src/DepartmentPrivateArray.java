public class DepartmentPrivateArray
{
    private EmployeePrivate[] employees;
    private ManagerPrivate[] managers;
    private DirectorPrivate[] directors;
    
    private int empCount;
    private int manCount;
    private int dirCount;
    
    public DepartmentPrivateArray()
    {
        employees=new EmployeePrivate[100];
        managers=new ManagerPrivate[20];
        directors=new DirectorPrivate[5];
        
        empCount=0;
        manCount=0;
        dirCount=0;
    }
    
    public void addEmployee(EmployeePrivate e)
    {
        employees[empCount]=e;
        empCount++;
    }
        
    public void addManager(ManagerPrivate m)
    {
        managers[manCount]=m;
        manCount++;
    }        
     
    public void addDirector(DirectorPrivate d)
    {
        directors[dirCount]=d;
        dirCount++;
    }
    
    public void showStaff()
    {
        for(int i=0;i<empCount;i++)
        {
            employees[i].show();
            System.out.println();
        }
        
        for(int i=0;i<manCount;i++)
        {
            managers[i].show();
            System.out.println();
        }
        
        for(int i=0;i<dirCount;i++)
        {
            directors[i].show();
            System.out.println();
        }        
    }
    
    public EmployeePrivate findEmployee(String n)
    {
        for(int i=0;i<empCount;i++)
        {
            if(employees[i].getName().equalsIgnoreCase(n))
                return employees[i];
        }
        return null;
    }
    
}
