package startbootstrap.demo.services;



import startbootstrap.demo.dtos.auth.RegisterDto;

import java.util.List;

public interface UserService {
    boolean registerUser(RegisterDto registerDto);

}
