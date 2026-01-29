import cv2
import matplotlib.pyplot as plt

img = cv2.imread('C:/Users/migue/Downloads/goku.jpg', cv2.IMREAD_GRAYSCALE)
imga = cv2.equalizeHist(img)

cv2.imshow("Original", img)
cv2.imshow("Ecualizada", imga)
cv2.waitKey(0)
cv2.destroyAllWindows()

plt.figure(figsize=(12, 6))

plt.subplot(2, 2, 1)
plt.imshow(img, cmap='gray')
plt.title('Imagen Original')
plt.axis('off')

plt.subplot(2, 2, 2)
plt.hist(img.ravel(), 256, [0, 256])
plt.title('Histograma Original')

plt.subplot(2, 2, 3)
plt.imshow(imga, cmap='gray')
plt.title('Imagen Ecualizada')
plt.axis('off')

plt.subplot(2, 2, 4)
plt.hist(imga.ravel(), 256, [0, 256])
plt.title('Histograma Ecualizada')

plt.show()