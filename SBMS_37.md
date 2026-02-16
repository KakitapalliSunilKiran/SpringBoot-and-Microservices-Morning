Flow of Spring Security :
========================

Delegating Filter Chain Proxy 
    ||
Filter chain Proxy 
    ||
Security Filter chain 
    ||
UserNamePasswordAuthentication Filter 
    ||
Authentication Manager (Provider Manager)
    ||
Authentication Provider
    ||
DAOAuthentication Provider 
    ||
UserDetails Service(loadUserByUserName-> repo layer (DB))
    ||
Database
===========================================================

Default Security : username is User and Password is the generated one 

CustomSecurity

Inmemory Authentication

DB Authentication

JWt

OAuth
====================================
 username as user
 password as generated one
===================================
 username as sunil
 password as kiran
====================================
Inmemory Authentication:
   for durgasoft we need 10 employees
   username
   password
=====================================
if invalid username and password ie 401
unauthorized access ie 403
========================================
