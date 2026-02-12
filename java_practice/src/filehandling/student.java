package filehandling;

import java.io.Serializable;

public class student implements Serializable {
int stuid;
String stuname;
student(int stuid,String stuname) {
	this.stuid=stuid;
	this.stuname=stuname;
}
}
