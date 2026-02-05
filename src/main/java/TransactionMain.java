import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionMain {
    public static void main(String[] args) throws SQLException {

         /*COMENZILE SQL
        START TRRANSACTION;
        COMMIT; -> CONFIRMA MODIFICARILE
        ROLLBACK; -> ANULEAZA MODIFICARILE

        tranzactie => propietatile ACID
        A atomicitate -> totul sau nimic
        C datele raman valida si constrangerile sunt respectate
        I izolare -> tranzactiile nu se incurca intre ele
        D durabilitate -> dupa commit datele raman salvate
        ACID -> baza tranzactionalitatii

        auto-commit = by default true
         */
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/companie_db", "root", "rootuser");
            connection.setAutoCommit(false);
            try {

                PreparedStatement preparedStatement1 = connection.prepareStatement("update angajati set salariu = salariu + ? where id = ?");
                PreparedStatement preparedStatement2 = connection.prepareStatement("update proiecte set buget = buget - ? where i = ?");

                preparedStatement1.setDouble(1, 3000);
                preparedStatement1.setInt(2, 1);

                preparedStatement2.setDouble(1, 500);
                preparedStatement2.setInt(2, 9999);

                preparedStatement1.executeUpdate();
                preparedStatement2.executeUpdate();
                connection.commit();
            }catch (Exception e){
                connection.rollback(); //daca apare eroare, anulam toate modificarile
                throw e;
            }
            connection.setAutoCommit(true);

        }catch (SQLException e){
            throw e;
        }

    }
}
