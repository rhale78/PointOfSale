package Server.Database;

import java.sql.*;

public class DatabaseInfo
{
    DatabaseDriverInfo driver;
    String name;
    String username;
    String password;
    String URL;
    int port;
    
    public DatabaseInfo(DatabaseDriverInfo driver, String URL, int port, String name, String username, String password)
    {
        setDriver(driver);
        setURL(URL);
        setPort(port);
        setName(name);
        setUsername(username);
        setPassword(password);
    }
    
    public String getURL()
    {
        return URL;
    }
    
    public void setURL(String URL)
    {
        if(URL!=null)
        {
            this.URL=URL;
        }
        else
        {
            this.URL="";
        }
    }
    
    public String getName()
    {
        return name;
    }    
    
    public void setName(String name)
    {
        if(name!=null)
        {
            this.name=name;
        }
        else
        {
            this.name="";
        }
    }
    
    public String getUsername()
    {
        return username;
    }
    
    public void setUsername(String username)
    {
        if(username!=null)
        {
            this.username=username;
        }
        else
        {
            this.username="";
        }
    }
    
    public java.lang.String getPassword()
    {
        return password;
    }
    
    public void setPassword(String password)
    {
        if(password!=null)
        {
            this.password=password;
        }
        else
        {
            this.password="";
        }
    }
    
    public DatabaseDriverInfo getDriver()
    {
        return driver;
    }
    
    public void setDriver(DatabaseDriverInfo driver)
    {
        this.driver = driver;
    }
    
    public int getPort()
    {
        return port;
    }
    
    public void setPort(int port)
    {
        this.port = port;
    }
    
    public String toString()
    {
        String completeURL=driver.getDriverProtocol()+":"+driver.getDriverSubProtocol()+"://"+URL;
        if(port!=0)
        {
            completeURL=completeURL+":"+port+"/";
        }
        else
        {
            if(name==null||name.equals(""))
            {
                completeURL=completeURL+"/";
            }
            else
            {
                completeURL=completeURL+"/"+name+"/";
            }
        }
        return completeURL;
    }
    
    public Connection getConnection() throws Exception
    {
        Connection conn=null;
        if(username==null||username.equals(""))
        {
            if(password==null||password.equals(""))
            {
                conn=DriverManager.getConnection(this.toString());
            }
        }
        else
        {
            if(password!=null||!password.equals(""))
            {
                conn=DriverManager.getConnection(this.toString(),username,password);
            }
        }
        return conn;
    }
}
