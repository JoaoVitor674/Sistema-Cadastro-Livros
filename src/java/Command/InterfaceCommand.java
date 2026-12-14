package Command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public interface InterfaceCommand {
    public void executar(HttpServletRequest request, HttpServletResponse response) throws Exception; 
}
