package fiap.com.br.mypass.pass;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Password {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;
    private String url;
    private String username;
    private String password;
}
