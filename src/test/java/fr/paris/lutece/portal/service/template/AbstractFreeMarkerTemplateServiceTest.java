/*
 * Copyright (c) 2002-2020, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */


package fr.paris.lutece.portal.service.template;

import fr.paris.lutece.util.html.HtmlTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.nio.file.Files;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

import freemarker.template.TemplateMethodModelEx;


/**
 * AbstractFreeMarkerTemplateService Test
 */
public class AbstractFreeMarkerTemplateServiceTest
{
    private static final int UPDATE_DELAY = 30;
    private static final String FILE_TEMPLATE_1 = "template1.html";
    private static final String FILE_TEMPLATE_2 = "template2.html";
    private static final String FILE_TEMPLATE_3 = "template3.html";
    private static final String FILE_TEMPLATE_4 = "template4.html";
    private static final String FILE_AUTO_INCLUDE = "auto_include.html";
    private static final String FILE_TEMPLATE_ESCAPING_HTML = "escaping.html";
    private static final String FILE_TEMPLATE_ESCAPING_JS = "escaping.js";
    private static final String FILE_AUTO_INCLUDE_WITH_INCLUDE = "auto_include_with_include.html";
    private static final String FILE_AUTO_INCLUDE_TOGGLE = "auto_include_toggle.html";
    private static final String FILE_AUTO_INCLUDE_CHANGE = "auto_include_change.html";
    private static final String EXPECTED_1 = "expected1.html";
    private static final String EXPECTED_2 = "expected2.html";
    private static final String EXPECTED_3 = "expected3.html";
    private static final String EXPECTED_4 = "expected4.html";
    
    private static final String MARK_VALUE = "value";
    private static final String VALUE_TEST = "test";
    
    private static final String PATH_TEMPLATES = "target/test-classes/";
    
    /**
     * Test of loadTemplate method, of class AbstractFreeMarkerTemplateService.
     * @throws java.io.IOException
     */
    @Test
    public void testLoadTemplate_String_String() throws IOException
    {
        System.out.println( "loadTemplate" );
        
        AbstractFreeMarkerTemplateService instance = getInstance( false );
        HtmlTemplate result = instance.loadTemplate( PATH_TEMPLATES , FILE_TEMPLATE_1 );
        String strExpected = Files.readString( new File( PATH_TEMPLATES + EXPECTED_1 ).toPath( ) );
        assertEquals( strExpected, result.getHtml() );
               
        instance = getInstance( true );
        result = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_1 );
        assertEquals( strExpected, result.getHtml() );
    }

    /**
     * Test of loadTemplate method, of class AbstractFreeMarkerTemplateService.
     * @throws java.io.IOException
     */
    @Test
    public void testLoadTemplate_4args() throws IOException
    {
        System.out.println( "loadTemplate" );
        AbstractFreeMarkerTemplateService instance = getInstance( false );
        Locale locale = Locale.US;
        Map<String, Object> model = new HashMap<>();
        model.put( MARK_VALUE , VALUE_TEST );
        HtmlTemplate result = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_2 , locale , model );
        String strExpected = Files.readString( new File( PATH_TEMPLATES + EXPECTED_2 ).toPath( ) );
        assertEquals( strExpected, result.getHtml() );
                
        instance = getInstance( true );
        result = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_2 , locale , model );
        assertEquals( strExpected, result.getHtml() );

    }

    /**
     * Test of loadTemplate method, of class AbstractFreeMarkerTemplateService.
     * @throws java.io.IOException
     */
    @Test
    public void testLoadTemplate_3args() throws IOException
    {
        System.out.println( "loadTemplate" );
        AbstractFreeMarkerTemplateService instance = getInstance( false );
        Locale locale = Locale.US;
        Map<String, Object> model = new HashMap<>();
        model.put( MARK_VALUE , VALUE_TEST );
        String strTemplate = Files.readString( new File( PATH_TEMPLATES + FILE_TEMPLATE_2 ).toPath( ) );
        HtmlTemplate result = instance.loadTemplateFromStringFtl( strTemplate , locale , model );
        String strExpected = Files.readString( new File( PATH_TEMPLATES + EXPECTED_2 ).toPath( ) );
        assertEquals( strExpected, result.getHtml() );
        
        instance = getInstance( true );
        result = instance.loadTemplateFromStringFtl( strTemplate , locale , model );
        assertEquals( strExpected, result.getHtml() );
    }

    /**
     * Test of resetConfiguration method, of class AbstractFreeMarkerTemplateService.
     */
    @Test
    public void testResetConfiguration()
    {
        System.out.println( "resetConfiguration" );
        AbstractFreeMarkerTemplateService instance = getInstance( true );
        instance.resetConfiguration();
    }

    /**
     * Test of resetCache method, of class AbstractFreeMarkerTemplateService.
     */
    @Test
    public void testResetCache()
    {
        System.out.println( "resetCache" );
        AbstractFreeMarkerTemplateService instance = getInstance( true );
        instance.resetCache();
    }

    /**
     * Test of getAutoIncludes method, of class AbstractFreeMarkerTemplateService.
     * @throws java.io.IOException
     */
    @Test
    public void testAutoIncludes() throws IOException
    {
        System.out.println( "AutoIncludes" );
        AbstractFreeMarkerTemplateService instance = getInstance( true );

        instance.initConfig( Locale.US );

        instance.addAutoInclude( FILE_AUTO_INCLUDE );
        
        List list = instance.getAutoIncludes();
        assertTrue( list.size() == 1 );

        HtmlTemplate result = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_3 );
        String strExpected = Files.readString( new File( PATH_TEMPLATES + EXPECTED_3 ).toPath( ) );
        assertEquals( strExpected, result.getHtml() );
        
        instance.removeAutoInclude( FILE_AUTO_INCLUDE );
        
        list = instance.getAutoIncludes();
        assertTrue( list.isEmpty() );

    }

    /**
     * Test of getAutoIncludes method, of class AbstractFreeMarkerTemplateService.
     * @throws java.io.IOException
     */
    @Test
    public void testAutoIncludesWithInclude() throws IOException
    {
        System.out.println( "AutoIncludes" );
        AbstractFreeMarkerTemplateService instance = getInstance( true );

        instance.initConfig( Locale.US );

        instance.addAutoInclude( FILE_AUTO_INCLUDE_WITH_INCLUDE );
        
        List list = instance.getAutoIncludes();
        assertTrue( list.size() == 1 );

        HtmlTemplate result = instance.loadTemplate(PATH_TEMPLATES, FILE_TEMPLATE_4 );
        String strExpected = Files.readString( new File( PATH_TEMPLATES + EXPECTED_4 ).toPath( ) );
        assertEquals( strExpected, result.getHtml() );
        
        instance.removeAutoInclude( FILE_AUTO_INCLUDE_WITH_INCLUDE );
        
        list = instance.getAutoIncludes();
       
        assertTrue( list.isEmpty() );

    }


    /**
     * An auto-include added while a template is processed (the activation of a commons library in the back office, on
     * another thread in real life) never breaks that processing: the processing keeps the configuration it started with,
     * and the next one sees the change. Deterministic: the change is made from inside the processing, by an auto-include
     * that calls a method of the model, while FreeMarker is going through the list of the auto-includes.
     */
    @Test
    public void testAutoIncludeAddedWhileProcessing( )
    {
        AbstractFreeMarkerTemplateService instance = getInstance( true );
        instance.initConfig( Locale.US );
        instance.addAutoInclude( FILE_AUTO_INCLUDE_CHANGE );
        instance.addAutoInclude( FILE_AUTO_INCLUDE );
        Map<String, Object> model = new HashMap<>( );
        model.put( "changeAutoIncludes", (TemplateMethodModelEx) listArguments -> {
            instance.addAutoInclude( FILE_AUTO_INCLUDE_TOGGLE );
            return "";
        } );

        HtmlTemplate result = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_3, Locale.US, model );

        assertEquals( "<!-- Freemarker Test Template -->'macro output'", result.getHtml( ).trim( ) );
        assertEquals( List.of( FILE_AUTO_INCLUDE_CHANGE, FILE_AUTO_INCLUDE, FILE_AUTO_INCLUDE_TOGGLE ), new ArrayList<>( instance.getAutoIncludes( ) ) );
        assertEquals( "toggled macro output", instance.loadTemplateFromStringFtl( "<@toggledMacro />", Locale.US, model ).getHtml( ) );
    }

    /**
     * An auto-include added at run time is kept when the configurations are built again, and the list returned by
     * getAutoIncludes follows the changes made after it was read (CommonsService reads it once, then removes and adds).
     */
    @Test
    public void testAutoIncludesKeptAfterReset( )
    {
        AbstractFreeMarkerTemplateService instance = getInstance( true );
        List<String> listAutoIncludes = instance.getAutoIncludes( );

        instance.addAutoInclude( FILE_AUTO_INCLUDE );
        assertTrue( listAutoIncludes.contains( FILE_AUTO_INCLUDE ) );

        instance.resetConfiguration( );
        HtmlTemplate result = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_3 );
        assertEquals( "<!-- Freemarker Test Template -->'macro output'", result.getHtml( ).trim( ) );

        instance.removeAutoInclude( FILE_AUTO_INCLUDE );
        assertTrue( listAutoIncludes.isEmpty( ) );
    }

    /**
     * An auto-import added at run time is kept when the configurations are built again, and removed on demand.
     */
    @Test
    public void testAutoImportsKeptAfterReset( )
    {
        AbstractFreeMarkerTemplateService instance = getInstance( true );
        instance.addAutoImport( "toggle", FILE_AUTO_INCLUDE_TOGGLE );
        instance.resetConfiguration( );

        assertEquals( "toggled macro output", instance.loadTemplateFromStringFtl( "<@toggle.toggledMacro />", Locale.US, new HashMap<>( ) ).getHtml( ) );
        assertEquals( Map.of( "toggle", FILE_AUTO_INCLUDE_TOGGLE ), instance.getAutoImports( ) );

        instance.removeAutoImport( "toggle" );
        assertTrue( instance.getAutoImports( ).isEmpty( ) );
    }

    /**
     * An implementation of the abstract class
     */
    public class AbstractFreeMarkerTemplateServiceImpl extends AbstractFreeMarkerTemplateService
    {

        @Override
        public String getAbsolutePathFromRelativePath( String strPath )
        {
            File fPath = new File( strPath );
            return fPath.getAbsolutePath();
        }

        @Override
        public String getDefaultPattern( Locale locale )
        {
            return "dd/mm/yyyy";
        }
    }
    
    /**
     * Test of setSharedVariable method, of class AbstractFreeMarkerTemplateService.
     */
    @Test
    public void testSetSharedVariable()
    {
        System.out.println( "setSharedVariable" );
        String name = "";
        Object obj = null;
        AbstractFreeMarkerTemplateService instance = getInstance( true );
        instance.setSharedVariable( name, obj );
    }
    
    
    
    /**
     * With HTML auto-escaping, an HTML template escapes the values it writes, while a JavaScript template writes them as
     * is: it escapes its strings itself with ?js_string.
     */
    @Test
    public void testAutoEscapingByTemplateType( )
    {
        AbstractFreeMarkerTemplateService instance = new AbstractFreeMarkerTemplateServiceImpl( );
        instance.setTemplateAutoEscape( true );
        instance.init( PATH_TEMPLATES, true );
        Map<String, Object> model = new HashMap<>( );
        model.put( MARK_VALUE, "a&b'c" );

        HtmlTemplate html = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_ESCAPING_HTML, Locale.FRANCE, model );
        HtmlTemplate js = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_ESCAPING_JS, Locale.FRANCE, model );

        assertEquals( "<p>a&amp;b&#39;c</p>", html.getHtml( ).trim( ) );
        assertEquals( "var url = 'a&b\\'c';", js.getHtml( ).trim( ) );
    }

    /**
     * HTML auto-escaping is the default: a service on which setTemplateAutoEscape was never called escapes the values
     * of an HTML template, and one that turns it off writes them as is.
     */
    @Test
    public void testAutoEscapingIsTheDefault( )
    {
        Map<String, Object> model = new HashMap<>( );
        model.put( MARK_VALUE, "<b>a&b</b>" );

        AbstractFreeMarkerTemplateService instance = new AbstractFreeMarkerTemplateServiceImpl( );
        instance.init( PATH_TEMPLATES );
        HtmlTemplate html = instance.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_ESCAPING_HTML, Locale.FRANCE, model );
        assertEquals( "<p>&lt;b&gt;a&amp;b&lt;/b&gt;</p>", html.getHtml( ).trim( ) );

        AbstractFreeMarkerTemplateService instanceOff = new AbstractFreeMarkerTemplateServiceImpl( );
        instanceOff.setTemplateAutoEscape( false );
        instanceOff.init( PATH_TEMPLATES );
        html = instanceOff.loadTemplate( PATH_TEMPLATES, FILE_TEMPLATE_ESCAPING_HTML, Locale.FRANCE, model );
        assertEquals( "<p><b>a&b</b></p>", html.getHtml( ).trim( ) );
    }

    /**
     * ?url percent-encodes a value written in a URL, in UTF-8.
     */
    @Test
    public void testUrlEscaping( )
    {
        AbstractFreeMarkerTemplateService instance = getInstance( true );
        Map<String, Object> model = new HashMap<>( );
        model.put( MARK_VALUE, "a&b=c d#é" );

        HtmlTemplate result = instance.loadTemplateFromStringFtl( "${value?url}", Locale.FRANCE, model );

        assertEquals( "a%26b%3Dc%20d%23%C3%A9", result.getHtml( ) );
    }

    /**
     * The templates are processed at the incompatible improvements level 2.3.35, whatever the flag of init, and so is
     * the object wrapper: a Boolean isXxx( ) method is a property (2.3.35) and ?c formats a decimal losslessly (2.3.32).
     */
    @Test
    public void testIncompatibleImprovementsLevel( )
    {
        Map<String, Object> model = new HashMap<>( );
        model.put( MARK_VALUE, 0.1d + 0.2d );
        model.put( "bean", new BeanWithBooleanIs( ) );
        String strTemplate = "${value?c} ${bean.expired?c}";

        for ( boolean bAcceptIncompatibleImprovements : new boolean [ ] { false, true } )
        {
            HtmlTemplate result = getInstance( bAcceptIncompatibleImprovements ).loadTemplateFromStringFtl( strTemplate, Locale.FRANCE, model );
            assertEquals( "0.30000000000000004 true", result.getHtml( ) );
        }
        AbstractFreeMarkerTemplateService instance = new AbstractFreeMarkerTemplateServiceImpl( );
        instance.init( PATH_TEMPLATES );
        assertEquals( "0.30000000000000004 true", instance.loadTemplateFromStringFtl( strTemplate, Locale.FRANCE, model ).getHtml( ) );
    }

    /**
     * A bean whose isXxx( ) method returns a Boolean object
     */
    public static class BeanWithBooleanIs
    {
        /**
         * @return true
         */
        public Boolean isExpired( )
        {
            return Boolean.TRUE;
        }
    }

    /**
     * Initialize an instance of the service
     * @param bAcceptIncompatibleImprovements
     * @return 
     */
    private AbstractFreeMarkerTemplateService getInstance( boolean bAcceptIncompatibleImprovements)
    {
        AbstractFreeMarkerTemplateService instance = new AbstractFreeMarkerTemplateServiceImpl();
        instance.init( PATH_TEMPLATES, bAcceptIncompatibleImprovements );
        instance.setTemplateUpdateDelay( UPDATE_DELAY );
        return instance;
    }
    
}
