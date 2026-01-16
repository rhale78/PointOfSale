package Server.Configuration;

import java.util.*;
import Server.Database.*;
import java.io.*;
import Server.Database.*;

//Singleton Pattern
public class Configuration
{
    static Configuration instance=null;
    static Vector databaseDriverList=null;
    static DatabaseInfo defaultDatabase=null;
    static String configFilename=null;
    static Vector configFile=new Vector();
    static int fileLocation=0;
    
    private Configuration()
    {
        loadConfigurationFile();
    }
    
    public static Configuration getInstance()
    {
        if(instance==null)
        {
            instance=new Configuration();
        }
        return instance;
    }
    
    public static String getConfigFilename()
    {
        if(configFilename==null)
        {
            configFilename=new String("C:\\Configuration.xml");
        }
        
        return configFilename;
    }
    
    public static void setConfigFilename(String filename)
    {
        configFilename=filename;
    }
    
    private static int getInitialNumberSpaces(String input)
    {
        //finds initial XML/HTML tag and returns # of spaces before
        return input.indexOf ("<")-1;
    }
    
    //given a complete XML line, replaces the data value with newvalue while preserving the XML tags
    private static String updateField(String line, String newvalue, int indention)
    {
        line=line.trim();
        
        String tag="";
        
        tag=line.substring (0,line.indexOf('>')+1);
        
        String endtag="<"+tag.replace ('<', '/');
        String tmp=tag+newvalue+endtag;
        String spaces="";
        for(int j=0;j<indention;j++)
        {
            spaces=spaces+" ";
        }
        return spaces+tmp;
    }
    
    private static String getConfigLine(boolean trim)
    {
        if(fileLocation>=configFile.size())
        {
            return "";
        }
        
        String line=(String)configFile.elementAt(fileLocation);
        if(trim==true)
        {
            line=line.trim();
        }
        fileLocation=fileLocation+1;
        return line;
    }
    
    private static String getNextLine()
    {
        return getConfigLine(true);
    }
    
    private static String getNextUntrimmedLine()
    {
        return getConfigLine(false);
    }
    
    private static void loadDefaults()
    {
        String line=getNextLine();
        
        while(!line.equals("</default>"))
        {
            if(line.equals("<database>"))
            {
                loadDefaultDatabase();
            }
            line=getNextLine();
        }
        return;
    }
    
    private static void loadDefaultDatabase()
    {
        String name="";
        String location="";
        String protocol="";
        String subprotocol="";
        int timeout=0;
        String URL="";
        int port=0;
        String name1="";
        String username="";
        String password="";

        String line=getNextLine();
        
        while(!line.equals ("</database>"))
        {
            if(line.startsWith ("<driverName>"))
            {
                name=line.replaceAll ("<driverName>|</driverName>","");
            }
            line=getNextLine();
            if(line.startsWith ("<location>"))
            {
                location=line.replaceAll ("<location>|</location>","");
            }
            line=getNextLine();
            if(line.startsWith ("<protocol>"))
            {
                protocol=line.replaceAll ("<protocol>|</protocol>","");
            }
            line=getNextLine();
            if(line.startsWith ("<subprotocol>"))
            {
                subprotocol=line.replaceAll ("<subprotocol>|</subprotocol>","");
            }
            line=getNextLine();
            if(line.startsWith ("<timeout>"))
            {
                String tmp=line.replaceAll ("<timeout>|</timeout>","");
                timeout=Integer.parseInt (tmp);
            }
            line=getNextLine();
            if(line.startsWith ("<URL>"))
            {
                URL=line.replaceAll ("<URL>|</URL>","");
            }
            line=getNextLine();
            if(line.startsWith ("<port>"))
            {
                String tmp=line.replaceAll ("<port>|</port>","");
                port=Integer.parseInt (tmp);
            }
            line=getNextLine();
            if(line.startsWith ("<name>"))
            {
                name1=line.replaceAll ("<name>|</name>","");
            }
            line=getNextLine();
            if(line.startsWith ("<username>"))
            {
                username=line.replaceAll ("<username>|</username>","");
            }
            line=getNextLine();
            if(line.startsWith ("<password>"))
            {
                password=line.replaceAll ("<password>|</password>","");
            }
            
            line=getNextLine();
        }
            
        DatabaseDriverInfo dbi=new DatabaseDriverInfo(name,location,protocol,subprotocol,timeout);
        defaultDatabase=new DatabaseInfo(dbi,URL, port, name1, username, password);

        return;
    }
    
    private static void loadDatabaseDriverList ()
    {
        databaseDriverList=new Vector();
        
        String line=getNextLine();
        
        while(!line.equals ("</databaseDrivers>"))
        {
            if(line.equals ("<driver>"))
            {
                String name="";
                String location="";
                String protocol="";
                String subprotocol="";
                int timeout=0;
                
                line=getNextLine();
                if(line.startsWith ("<driverName>"))
                {
                    name=line.replaceAll ("<driverName>|</driverName>","");
                }

                line=getNextLine();
                if(line.startsWith ("<location>"))
                {
                    location=line.replaceAll ("<location>|</location>","");
                }
                
                line=getNextLine();
                if(line.startsWith ("<protocol>"))
                {
                    protocol=line.replaceAll ("<protocol>|</protocol>","");
                }
                
                line=getNextLine();
                if(line.startsWith ("<subprotocol>"))
                {
                    subprotocol=line.replaceAll ("<subprotocol>|</subprotocol>","");
                }
                
                line=getNextLine();
                if(line.startsWith ("<timeout>"))
                {
                    String tmp=line.replaceAll ("<timeout>|</timeout>","");
                    timeout=Integer.parseInt (tmp);
                }
                
                DatabaseDriverInfo info=new DatabaseDriverInfo (name,location,protocol,subprotocol,timeout);
                
                databaseDriverList.addElement (info);
            }
            
            line=getNextLine();
        }
        return;
    }
    
    private void loadConfigurationFile()
    {
        loadConfigFile();
    }
    
    public static Vector getDatabaseDriverList()
    {
        if(databaseDriverList==null)
        {
            databaseDriverList=new Vector();
        }
        
        if(instance!=null)
        {
            return databaseDriverList;
        }
        else
        {
            getInstance();
            return databaseDriverList;
        }
    }
    
    private static void loadConfigFile()
    {
        File config=new File(getConfigFilename());
        if(config.exists()==false)
        {
            configFile=new Vector();
            return;
        }
        
        fileLocation=0;
        
        try
        {
            LineNumberReader reader=new LineNumberReader(new FileReader(config));
            String input;
            input=reader.readLine();
            while(input!=null)
            {
                configFile.addElement (input);
                input=reader.readLine();
            }
            reader.close ();
        }
        catch(Exception e)
        {
        }
        
        parseConfigFile();
    }
    
    private static void parseConfigFile()
    {
        int configSize=configFile.size();
        while(fileLocation<configSize)
        {
            String line=getNextLine();            
            
            if(line.equals("<configuration>"))
            {
                while(fileLocation<configSize)
                {
                    line=getNextLine();
                    if(line.equals("<databaseDrivers>"))
                    {
                        loadDatabaseDriverList();
                        line=getNextLine();
                    }
                    if(line.equals("<default>"))
                    {
                        loadDefaults();
                        line=getNextLine();
                    }
                    line=getNextLine();
                }
            }
            line=getNextLine();
        }
    }
    
    private static void updateConfigurationFile()
    {
        int configSize=configFile.size();
        
        fileLocation=0;
        
        while(fileLocation<configSize)
        {
            String line=getNextLine();            
            
            //need to add code to handle non-existant config file and config
            //entries
            if(line.equals("<configuration>"))
            {
                while(fileLocation<configSize)
                {
                    line=getNextLine();
                    if(line.equals("<default>"))
                    {
                        updateDatabaseInformation();
                        line=getNextLine();
                    }
                }
            }
            line=getNextLine();
        }
    }

    private static void updateDatabaseInformation()
    {
        String update="";
        
        String untrimmed=getNextUntrimmedLine();
        String line=untrimmed.trim();
        int indention=getInitialNumberSpaces(untrimmed);
        DatabaseDriverInfo driver=defaultDatabase.getDriver();
        
        while(!line.equals ("</database>"))
        {
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<driverName>"))
            {
                update=updateField(line,driver.getDriverName(),indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<location>"))
            {
                update=updateField(line,driver.getDriverLocation(),indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<protocol>"))
            {
                update=updateField(line,driver.getDriverProtocol(),indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<subprotocol>"))
            {
                update=updateField(line,driver.getDriverSubProtocol(),indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<timeout>"))
            {
                update=updateField(line,driver.getDriverTimeout()+"",indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<URL>"))
            {
                update=updateField(line,defaultDatabase.getURL(),indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<port>"))
            {
                update=updateField(line,defaultDatabase.getPort()+"",indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<name>"))
            {
                update=updateField(line,defaultDatabase.getName(),indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<username>"))
            {
                update=updateField(line,defaultDatabase.getUsername(),indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
            if(line.startsWith ("<password>"))
            {
                update=updateField(line,defaultDatabase.getPassword(),indention);
                configFile.setElementAt (update, fileLocation-1);
            }
            
            untrimmed=getNextUntrimmedLine();
            line=untrimmed.trim();
            indention=getInitialNumberSpaces(untrimmed);
        }
        return;
    }
    
    private static void saveConfigurationFile()
    {
        File config=new File(getConfigFilename());
        if(config.exists()==false)
        {
            configFile=new Vector();
            return;
        }
        
        fileLocation=0;
        
        try
        {
            FileWriter writer=new FileWriter(config);
            
            for(int j=0;j<configFile.size();j++)
            {
                String tmp=(String)configFile.elementAt(j);
                tmp=tmp+"\r\n";
                writer.write(tmp);
            }
            writer.close();
        }
        catch(Exception e)
        {
        }
    }
    
    public static void setDefaultDatabase(DatabaseInfo database)
    {
        defaultDatabase=database;
        updateConfigurationFile();
        saveConfigurationFile();
    }
    
    public static DatabaseInfo getDefaultDatabase ()
    {
        return defaultDatabase;
    }

    public static void main(String args[])
    {
    }
}
