<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>

<h1>AdminSuccess</h1>
<html:form action="adminupdate">
<pre>
OLD_UNAME:   <html:text property="oldusername"/>
NEW_UNAME:   <html:text property="newusername"/>
OLD_PWD:     <html:text property="oldpassword"/>
NEW_PWD:     <html:text property="newpassword"/>
      <html:submit value="ADMIN_UPDATE" />
</pre>
</html:form>