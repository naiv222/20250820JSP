package com.du.dto;

public class EmpDept {
	private int emp;
	private String ename;
	private int sal;
	private int deptno;
	private String dname;
	private String loc;
	public int getEmp() {
		return emp;
	}
	public void setEmp(int emp) {
		this.emp = emp;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
	public int getDeptno() {
		return deptno;
	}
	public void setDeptno(int deptno) {
		this.deptno = deptno;
	}
	public String getDname() {
		return dname;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	
	@Override
	public String toString() {
		return "EmpDept [emp=" + emp + ", ename=" + ename + ", sal=" + sal + ", deptno=" + deptno + ", dname=" + dname
				+ ", loc=" + loc + "]";
	}
	
	
}
