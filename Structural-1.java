Structural-Adaptor pattern

Use Case: A Student App expects JSON data, but an Old Database gives XML. We use an Adapter to convert XML → JSON.

// Old system
class XMLData {
    public String getXML() {
        return "<student><name>Alice</name></student>";
    }
}

// Target Interface
interface JSONData {
    String getJSON();
}

// Adapter
class XMLtoJSONAdapter implements JSONData {
    private XMLData xmlData;
    public XMLtoJSONAdapter(XMLData xmlData) {
        this.xmlData = xmlData;
    }
    @Override
    public String getJSON() {
        String xml = xmlData.getXML();
        return "{ \"student\": { \"name\": \"Alice\" } }"; // simple mock conversion
    }
}

public class AdapterDemo {
    public static void main(String[] args) {
        XMLData xmlData = new XMLData();
        JSONData jsonData = new XMLtoJSONAdapter(xmlData);

        System.out.println("Converted JSON: " + jsonData.getJSON());
    }
}
