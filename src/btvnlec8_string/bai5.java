/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnlec8_string;
public class bai5 {

    public static void main(String[] args) {
        String url = "https://dtu.edu.vn/portals/0/home.aspx";

        int protocolEnd = url.indexOf("://");
        String protocol = url.substring(0, protocolEnd);

        int domainStart = protocolEnd + 3;
        int pathStart = url.indexOf("/", domainStart);

        String domain;
        String path;

        if (pathStart != -1) {
            domain = url.substring(domainStart, pathStart);
            path = url.substring(pathStart);
        } else {
            domain = url.substring(domainStart);
            path = "";
        }

        System.out.println("Protocol: " + protocol);
        System.out.println("Domain: " + domain);
        System.out.println("Path: " + path);
    }
}

