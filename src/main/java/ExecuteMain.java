import java.sql.*;

public class ExecuteMain {

    public static void main(String[] args) {
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/companie_db", "root", "rootuser");

            //apel cu execute a procedurii stocate
            String procedureCall = "{call angajati_peste_salariu(?)}";
            CallableStatement callableStatement = connection.prepareCall(procedureCall);
            callableStatement.setDouble(1, 8000);
            //apelat cu execute()
            boolean hasResultSet = callableStatement.execute();
            if (hasResultSet){
                ResultSet rs = callableStatement.getResultSet();
                while (rs.next()){
                    System.out.println(rs.getInt("id") + " " + rs.getString("nume"));
                }
            }

        }catch (SQLException e){
            System.out.println(e.getErrorCode());
        }
    }
}
