package com.klef.fsad.klef.exam;

import org.hibernate;
import java.util.Date;
import session factory;

public class clientdemo {
	session s=new session()
			transaction t=begintransaction()
			inventory i=new inventory
			i.name='ananya'
			i.date=new date
			s.save(i)
			t.compute()
			t=s.begintransacrtion()
			inventory x=s.get(inventory class,i,id)
			t.compute()
			s.close()
}
