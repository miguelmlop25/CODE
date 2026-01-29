import cv2
# kernel de tamaño 5x5
# estos son los 3 tipos de estrcuturas
element = cv2.getStructuringElement(cv2.MORPH_CROSS, (5,5))
print('Estructura punto de Cruz')
print(element)
                                    
element1 = cv2.getStructuringElement(cv2.MORPH_ELLIPSE, (5,5))
print('Elipse')
print(element1)

element2 = cv2.getStructuringElement(cv2.MORPH_RECT, (5,5))
print('Estructura de un rectángulo')
print(element2)
                                  
