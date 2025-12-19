<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>

<h1>LOGIN FORM</h1>

<html:form action="login">
<pre>
USERNAME:<html:text property="username"/><html:errors property="username"/>
PASSWORD:<html:password property="password"/><html:errors property="password"/>
ROLE:    <html:select property="role"><html:errors property="role"/>
      <html:option value="admin">ADMIN</html:option>
      <html:option value="employee">EMPLOYEE</html:option>
      <html:option value="user">USER</html:option>
     </html:select>
    <html:submit value="LOGIN..."/>
</pre>
</html:form>
<html:link action="/adminforward" module="/admin">CLICK TO Redirect To ADMIN</html:link>