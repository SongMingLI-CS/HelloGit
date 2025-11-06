package edu.biwu.schema.demo4j;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.util.List;

public class DOM4JTest {
    public static void main(String[] args)  throws DocumentException {
        //利用SaxReader读取XML文件
        Document document = new SAXReader().read("day01-xml-json/src/Demo03.xml");
        //System.out.println(document);有输出代表加载成功
        //利用Document对象获取根元素
        Element rootElement = document.getRootElement();
        System.out.println(rootElement.getName());
        System.out.println("------------------------------------");
        //获取根节点下所有子节点
        List<Element> elements = rootElement.elements();
        //遍历所有子节点,接着进一步获取子节点中的内容
        for (Element element : elements) {
            System.out.println(
                    element.getName() + " "+
                            element.attributeValue("pid")
                    + " " +element.attributeValue("color")
            );
            for (Element ele : (List<Element>)element.elements()){
                System.out.println(ele.getName() + " " + ele.getText()
                    + " " + ele.attributeValue("name"));
                System.out.println("------------------------------------");
            }

        }
        //获取当前遍历的product元素中的子元素

    }
}
