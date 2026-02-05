import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException{
        //realizarea conexiunii catre mysql

            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/companie_db", "root", "rootuser");

            //select clasic+ view + select cu function
            Statement statement = connection.createStatement();
            //file changed
            String sqlQuertSelect = "select nume, prenume, salariu, salariu_anual(salariu) as salariu_pe_an\n" +
                    "from angajati;";
            ResultSet resultSet = statement.executeQuery(sqlQuertSelect);
            while (resultSet.next()){
                //int id = resultSet.getInt("id");
                String nume = resultSet.getString("nume");
                String prenume = resultSet.getString("prenume");
                Double salariu = resultSet.getDouble("salariu");
                Double salariu_an = resultSet.getDouble("salariu_pe_an");
                System.out.println( nume + " "+ prenume + " " + salariu + " "+ salariu_an);
            }

            //update
            String queryUpdate = "update angajati set salariu = 999 where id = 3;";
            int resultUpdate = statement.executeUpdate(queryUpdate);
            if (resultUpdate == 1){
                System.out.println("update successful");
            } else {
                System.out.println("error in update");
            }

        //insert
        String insertQuery = "insert into angajati_proiecte values (null, 4,1,30)";
            int resultInsert = statement.executeUpdate(insertQuery);
            if (resultInsert==1){
                System.out.println("insert succesful");
            } else {
                System.out.println("error in insert");
            }


         //   delete
        String deleteQuery = "delete from angajati_proiecte where id = 6";
            int resultDelete = statement.executeUpdate(deleteQuery);
        if (resultDelete == 1){
            System.out.println("delete successful");
        } else {
            System.out.println("error in delete");
        }

        //prepared statement
        String sqlPreparedStatement = "update angajati set salariu = ? where id = ?;";
        PreparedStatement statementPrepared = connection.prepareStatement(sqlPreparedStatement);
        //trimiterea parametrilor
        statementPrepared.setDouble(1,99);
        statementPrepared.setInt(2,3);
        int resultStatementPreparedUpdate = statementPrepared.executeUpdate();
        if (resultStatementPreparedUpdate==1){
            System.out.println("actualizare cu succes");
        } else {
            System.out.println("update failed");
        }

        //apel de procedura stocata
        String call = "{call lista_angajati()}";
        CallableStatement cs = connection.prepareCall(call);
        ResultSet rs = cs.executeQuery();
        while (rs.next()){
            System.out.println(
                    rs.getString("nume") + rs.getString("prenume")
            );
        }

//        call numar_angajati(@nr);
//        select @nr;
        //apel procedura stocata cu param OUT
        String callOut = "{call numar_angajati(?)}";
        CallableStatement callableStatement2 = connection.prepareCall(callOut);
        callableStatement2.registerOutParameter(1, Types.INTEGER);
        callableStatement2.execute();
        int resultCallOut = callableStatement2.getInt(1);
        System.out.println("total angajati = "+ resultCallOut);




    }
}
