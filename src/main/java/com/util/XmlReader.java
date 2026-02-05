package com.util;

import com.model.Modelbean;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class XmlReader {

    public static List<Modelbean> readXml(InputStream xmlStream) throws Exception {

        List<Modelbean> list = new ArrayList<>();

        Document document = DocumentBuilderFactory
                .newInstance()
                .newDocumentBuilder()
                .parse(xmlStream);

        NodeList nodes = document.getElementsByTagName("record");

        for (int i = 0; i < nodes.getLength(); i++) {

            Element element = (Element) nodes.item(i);

            Modelbean bean = new Modelbean();
            bean.setId(element.getElementsByTagName("id").item(0).getTextContent());
            bean.setName(element.getElementsByTagName("name").item(0).getTextContent());
            bean.setAmount(
                    Double.valueOf(
                            element.getElementsByTagName("amount").item(0).getTextContent()
                    )
            );

            list.add(bean);
        }

        return list;
    }
}
