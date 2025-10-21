package grails.plugins.qrcode

import grails.testing.services.ServiceUnitTest
import spock.lang.Specification

import javax.imageio.IIOImage
import javax.imageio.ImageIO
import javax.imageio.ImageWriteParam
import javax.imageio.ImageWriter
import java.awt.image.BufferedImage


class QrCodeServiceTests extends Specification implements  ServiceUnitTest<QrCodeService> {

    void "test simple render"() {
        when:
        OutputStream outputStream = new ByteArrayOutputStream()
        service.renderPng('test', 30, outputStream)
        byte[] out = outputStream.toByteArray()

        then:
        png == out

        where:
        png = this.class.getResource('/qrcode.png').bytes
        // a 30 by 30 png image of the word "test" in a QRCode
    }

}
