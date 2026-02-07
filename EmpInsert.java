import java.sql.*;
import java.util.*; 
public class EmpInsert 
{
    public static void main(String[] args) {
        try {
            String no,na,sal,sql;
            Scanner s=new Scanner(System.in);
            Class.forName("oracle.jdbc.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","mca","mca");
            System.out.println("connected.."+con);
		Statement st = con.createStatement();
        System.out.println("enter the no ,name and salary");
        no=s.nextLine();
        na=s.nextLine();
        sal=s.nextLine();
        sql="insert into empl values("+no + ","+na+ ","+sal +")";
        st.executeQuery(sql);
		ResultSet rs = st.executeQuery("select * from empl");
		while(rs.next())
		{
			System.out.println(rs.getString(1) + "  " + rs.getString(2));
		}
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
         
    }
 
}