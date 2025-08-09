package genericslib;

import java.util.Properties;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
public class ReadDataFromPropertyFile {

	public String getData(String key) throws FileNotFoundException, IOException {
		Properties p=new Properties();
		p.load(new FileInputStream("./src/test/resources/data.properties"));
		return p.getProperty(key);
	}
}
