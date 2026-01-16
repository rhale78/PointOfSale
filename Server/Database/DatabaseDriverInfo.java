package Server.Database;

public class DatabaseDriverInfo
{
    private String driverName;
    private String driverLocation;
    private String protocol;
    private String subProtocol;
    private int timeOut;
    
    public DatabaseDriverInfo()
    {
    }
    
    public DatabaseDriverInfo(String name,String location,String protocol,String subprotocol, int timeout)
    {
        setDriverName(name);
        
        if(location.equals("System"))
        {
            setDriverLocation("");
        }
        else
        {
            setDriverLocation(location);
        }
        
        setDriverProtocol(protocol);
        setDriverSubProtocol(subprotocol);
        setDriverTimeout(timeout);
    }
    
    public void setDriverName(String name)
    {
        if(name!=null)
        {
            driverName=name;
        }
        else
        {
            driverName="";
        }
    }

    public void setDriverLocation(String location)
    {
        if(location!=null||location.equals("System"))
        {
            driverLocation=location;
        }
        else
        {
            driverLocation="";
        }
    }

    public void setDriverProtocol(String protocol)
    {
        if(protocol!=null)
        {
            this.protocol=protocol;
        }
        else
        {
            this.protocol="";
        }
    }
    
    public void setDriverSubProtocol(String subProtocol)
    {
        if(subProtocol!=null)
        {
            this.subProtocol=subProtocol;
        }
        else
        {
            this.subProtocol="";
        }
    }
    
    public void setDriverTimeout(int timeout)
    {
        timeOut=timeout;
    }
    
    public String getDriverName()
    {
        return driverName;
    }
    
    public String getDriverLocation()
    {
        return driverLocation;
    }
    
    public String getDriverProtocol()
    {
        return protocol;
    }
    
    public String getDriverSubProtocol()
    {
        return subProtocol;
    }
    
    public int getDriverTimeout()
    {
        return timeOut;
    }
    
    public String toString()
    {
        return driverName;
    }
}
