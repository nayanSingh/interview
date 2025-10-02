package readdata.fileHandling;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.io.File;

public class ReadXMLFile {

    public static void main(String[] args) {
        try {
            // Step 1: Load the XML file
            File file = new File("D:/employee.xml");

            // Step 2: Create a DocumentBuilderFactory and DocumentBuilder
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            // Step 3: Parse the XML file into a Document object
            Document doc = dBuilder.parse(file);

            // Normalize XML structure
            doc.getDocumentElement().normalize();

            System.out.println("Root Element: " + doc.getDocumentElement().getNodeName());

            // Step 4: Get all <employee> nodes
            NodeList employeeList = doc.getElementsByTagName("employee");

            // Step 5: Iterate through each employee node
            for (int i = 0; i < employeeList.getLength(); i++) {
                Node employeeNode = employeeList.item(i);

                // Step 6: Check if it's an element node (which represents <employee>)
                if (employeeNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element employeeElement = (Element) employeeNode;

                    // Step 7: Extract and print data from <employee> node
                    String id = employeeElement.getElementsByTagName("id").item(0).getTextContent();
                    String name = employeeElement.getElementsByTagName("name").item(0).getTextContent();
                    String department = employeeElement.getElementsByTagName("department").item(0).getTextContent();
                    String salary = employeeElement.getElementsByTagName("salary").item(0).getTextContent();

                    System.out.println("Employee ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Department: " + department);
                    System.out.println("Salary: " + salary);
                    System.out.println("----------------------");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

